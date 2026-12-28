// js/api.js — спільні функції для запитів на бекенд
const STATUSES = {
  RECEIVED: 'Przyjęte',
  IN_PROGRESS: 'W trakcie',
  WAITING_FOR_PARTS: 'Czeka na części',
  READY_FOR_PICKUP: 'Gotowe do odbioru'
};

async function api(url, method = 'GET', data) {
  let res;
  try {
    res = await fetch(url, {
      method,
      headers: data ? { 'Content-Type': 'application/json' } : {},
      body: data ? JSON.stringify(data) : undefined
    });
  } catch (_) {
    throw new Error('Brak połączenia z serwerem.');
  }

  const body = await res.json().catch(() => null);
  if (!res.ok) {
    const fields = Object.entries(body?.fields || {})
      .map(([name, msg]) => `${name}: ${msg}`)
      .join('; ');
    const error = new Error(fields || body?.error || `Błąd serwera (${res.status})`);
    error.status = res.status;
    throw error;
  }
  return body;
}

// тексти від користувача не можна вставляти в innerHTML без екранування
function escapeHtml(text) {
  const div = document.createElement('div');
  div.textContent = text;
  return div.innerHTML;
}
