// Un palier : VUS utilisateurs virtuels se partagent les 100 questions, sans pause entre deux demandes.
// Seuls des temps et des codes HTTP sont enregistrés : jamais les questions ni les brouillons.
import { check } from "k6";
import exec from "k6/execution";
import http from "k6/http";
import { Gauge, Rate, Trend } from "k6/metrics";

const API = __ENV.API || "http://localhost:8080/api";
const VUS = Number(__ENV.VUS || 1);
const PROFILE = __ENV.PROFILE || "baseline";
const OUT = __ENV.OUT;

// k6 ne lit pas le YAML : on extrait les seules lignes « question: "..." »
const questions = ["questions.yaml", "questions-test.yaml"].flatMap((file) =>
    [...open(`../happiness-rag-eval/data/${file}`).matchAll(/^\s+question:\s*(".*")\s*$/gm)].map((match) => JSON.parse(match[1])),
);
if (questions.length !== 100) {
    throw new Error(`100 questions attendues, ${questions.length} lues`);
}

const draftDuration = new Trend("draft_duration", true);
const draftErrors = new Rate("draft_errors");
const seriesSeconds = new Gauge("series_seconds");

export const options = {
    // Une seule file de 100 questions, chaque utilisateur prend la suivante dès qu'il est libre
    scenarios: {
        drafts: { executor: "shared-iterations", vus: VUS, iterations: questions.length, maxDuration: "20m" },
    },
    summaryTrendStats: ["avg", "med", "p(95)", "max"],
};

function draft(question) {
    return http.post(`${API}/drafts`, JSON.stringify({ question, profile: PROFILE, limit: 5 }), {
        headers: { "Content-Type": "application/json" },
        timeout: "300s",
    });
}

// Chauffe : charge le modèle, hors mesure
export function setup() {
    check(draft("Bonjour, quels sont vos horaires ?"), { "chauffe réussie": (r) => r.status === 200 });
    return { start: Date.now() };
}

export default function () {
    const response = draft(questions[exec.scenario.iterationInTest]);
    draftDuration.add(response.timings.duration);
    draftErrors.add(response.status !== 200);
}

export function teardown({ start }) {
    seriesSeconds.add((Date.now() - start) / 1000);
}

export function handleSummary({ metrics }) {
    const time = metrics.draft_duration.values;
    const seconds = metrics.series_seconds.values.value;
    const result = {
        profile: PROFILE,
        users: VUS,
        drafts: questions.length,
        errors: metrics.draft_errors.values.passes,
        seconds: Number(seconds.toFixed(1)),
        draftsPerMinute: Number(((60 * questions.length) / seconds).toFixed(1)),
        meanMs: Math.round(time.avg),
        p50Ms: Math.round(time.med),
        p95Ms: Math.round(time["p(95)"]),
        maxMs: Math.round(time.max),
    };
    const line = `${JSON.stringify(result)}\n`;
    return OUT ? { stdout: line, [OUT]: line } : { stdout: line };
}
