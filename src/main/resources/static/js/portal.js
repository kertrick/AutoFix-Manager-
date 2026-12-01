// js/portal.js
document.getElementById('portalForm').addEventListener('submit', (e) => {
  e.preventDefault();
  const code = document.getElementById('codeInput').value.trim().toUpperCase();
  const found = loadOrders().find((order) => order.code === code);
  const info = document.getElementById('portalInfo');

  info.innerHTML = found
    ? `<strong>${found.car}</strong><br>Status: <strong>${found.status}</strong><br>Opis: ${found.issue}`
    : '❌ Nie znaleziono zgłoszenia o takim kodzie.';
});