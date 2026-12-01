// js/order.js
document.getElementById('orderForm').addEventListener('submit', async (e) => {
  e.preventDefault();

  const order = {
    code: generateCode(),
    status: STATUSES[0],
    client: document.getElementById('clientName').value.trim(),
    phone: document.getElementById('clientPhone').value.trim(),
    car: `${document.getElementById('brand').value.trim()} ${document.getElementById('model').value.trim()} (${document.getElementById('plate').value.trim().toUpperCase()})`,
    vin: document.getElementById('vin').value.trim().toUpperCase(),
    mileage: document.getElementById('mileage').value,
    issue: document.getElementById('issue').value.trim()
  };

  try {
    const res = await fetch('/api/orders', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(order)
    });
    if (res.ok) Object.assign(order, await res.json());
  } catch (_) {}

  const orders = loadOrders();
  orders.unshift(order);
  saveOrders(orders);

  document.getElementById('createdMsg').innerHTML =
    `✅ Dodano! Kod klienta: <strong>${order.code}</strong>`;
  e.target.reset();
});