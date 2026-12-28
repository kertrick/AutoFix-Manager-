// js/portal.js
document.getElementById('portalForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  const code = document.getElementById('codeInput').value.trim().toUpperCase();
  const info = document.getElementById('portalInfo');
  info.textContent = 'Szukam...';

  try {
    const order = await api(`/api/public/track/${encodeURIComponent(code)}`);
    info.innerHTML = `<strong>${escapeHtml(`${order.brand} ${order.model}`)}</strong><br>Status: <strong>${STATUSES[order.status]}</strong><br>Opis: ${escapeHtml(order.faultDescription)}`;
  } catch (err) {
    info.textContent = err.status === 404
      ? '❌ Nie znaleziono zgłoszenia o takim kodzie.'
      : `❌ ${err.message}`;
  }
});
