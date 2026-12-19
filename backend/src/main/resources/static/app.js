// URL relatives : la page est servie sous /api/, les endpoints aussi.
// Tout texte est inséré avec textContent : la sortie du LLM n'est jamais interprétée comme du HTML.
const byId = (id) => document.getElementById(id);

async function fetchJson(url, options) {
    const response = await fetch(url, options);
    const body = await response.json().catch(() => null);
    if (!response.ok) {
        throw new Error((body && (body.detail || body.error)) || `Erreur HTTP ${response.status}`);
    }
    return body;
}

function element(tag, text, className) {
    const node = document.createElement(tag);
    node.textContent = text;
    if (className) node.className = className;
    return node;
}

function show(view) {
    for (const button of document.querySelectorAll('nav button')) {
        button.classList.toggle('active', button.dataset.view === view);
    }
    byId('view-ask').hidden = view !== 'ask';
    byId('view-documents').hidden = view !== 'documents';
}

function setStatus(text, state = '') {
    byId('status').textContent = text;
    byId('status').className = state;
}

async function openDocument(id) {
    show('documents');
    for (const button of document.querySelectorAll('#document-list button')) {
        button.classList.toggle('active', button.dataset.id === id);
    }
    try {
        const doc = await fetchJson(`documents/${encodeURIComponent(id)}`);
        byId('document-title').textContent = doc.title;
        byId('document-content').textContent = doc.content;
    } catch (error) {
        byId('document-title').textContent = error.message;
        byId('document-content').textContent = '';
    }
}

const CITATION = / ?\[\d+(?:\s*[,;]\s*\d+)*\]/g;
// Le brouillon tel que reçu : c'est lui qu'on copie, pas le texte affiché
let email = '';

function showSource(number) {
    const item = byId(`source-${number}`);
    item.scrollIntoView({behavior: 'smooth', block: 'center'});
    item.classList.add('highlight');
    setTimeout(() => item.classList.remove('highlight'), 1500);
}

// Remplace chaque [n] par une pastille cliquable ; les numéros sans source restent en texte
function renderEmail(text, sources) {
    const known = new Set(sources.map((source) => source.number));
    const nodes = text.split(/(\[\d+(?:\s*[,;]\s*\d+)*\])/).flatMap((part, index) => {
        if (index % 2 === 0) return [part];
        const numbers = part.match(/\d+/g).map(Number);
        if (!numbers.every((number) => known.has(number))) return [part];
        return numbers.map((number) => {
            const chip = element('button', String(number), 'cite');
            chip.type = 'button';
            chip.title = `Voir la source ${number}`;
            chip.addEventListener('click', () => showSource(number));
            return chip;
        });
    });
    byId('email').replaceChildren(...nodes);
}

function renderSource(source) {
    const item = element('li', '', source.cited ? 'cited' : '');
    item.id = `source-${source.number}`;
    const link = element('button', [source.documentTitle, ...source.headings].join(' > '), 'link');
    link.type = 'button';
    link.addEventListener('click', () => openDocument(source.documentId));
    item.append(element('span', String(source.number), 'number'), link, element('span', source.cited ? 'cité' : 'non cité', 'badge'), element('p', source.content));
    return item;
}

byId('ask-form').addEventListener('submit', async (event) => {
    event.preventDefault();
    const submit = byId('submit');
    submit.disabled = true;
    byId('result').hidden = true;
    setStatus('Rédaction en cours…', 'loading');
    try {
        const draft = await fetchJson('drafts', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({
                question: byId('question').value,
                profile: byId('profile').value,
                limit: Number(byId('limit').value),
            }),
        });
        email = draft.email;
        renderEmail(draft.email, draft.sources);
        byId('sources').replaceChildren(...draft.sources.map(renderSource));
        byId('warning').hidden = draft.sources.some((source) => source.cited);
        byId('copy').textContent = 'Copier sans les numéros de sources';
        byId('result').hidden = false;
        setStatus('');
    } catch (error) {
        setStatus(error.message, 'error');
    } finally {
        submit.disabled = false;
    }
});

byId('copy').addEventListener('click', async () => {
    const text = email.replace(CITATION, '');
    try {
        await navigator.clipboard.writeText(text);
        byId('copy').textContent = 'Copié';
    } catch {
        byId('copy').textContent = 'Copie impossible';
    }
});

for (const button of document.querySelectorAll('nav button')) {
    button.addEventListener('click', () => show(button.dataset.view));
}

fetchJson('search/profiles').then((profiles) => {
    byId('profile').replaceChildren(...profiles.map((profile) => element('option', profile)));
    byId('profile').value = 'baseline';
}).catch((error) => setStatus(error.message, 'error'));

fetchJson('documents').then((documents) => {
    byId('document-list').replaceChildren(...documents.map((doc) => {
        const item = document.createElement('li');
        const link = element('button', doc.title, 'link');
        link.type = 'button';
        link.dataset.id = doc.id;
        link.addEventListener('click', () => openDocument(doc.id));
        item.append(link);
        return item;
    }));
}).catch((error) => byId('document-title').textContent = error.message);
