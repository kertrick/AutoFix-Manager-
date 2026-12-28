// js/order.js
document.getElementById('orderForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  const form = e.target;
  const button = form.querySelector('button');
  const msg = document.getElementById('createdMsg');
  const value = (id) => document.getElementById(id).value.trim();

  const order = {
    customerName: value('clientName'),
    phoneNumber: value('clientPhone').replace(/[\s\-()]/g, ''),
    brand: value('brand'),
    model: value('model'),
    registrationNumber: value('plate').toUpperCase(),
    vin: value('vin').toUpperCase(),
    mileage: Number(value('mileage')),
    faultDescription: value('issue')
  };

  button.disabled = true;
  msg.textContent = 'Zapisywanie...';
  try {
    const created = await api('/api/orders', 'POST', order);
    msg.innerHTML = `✅ Dodano! Kod klienta: <strong>${escapeHtml(created.accessCode)}</strong>`;
    form.reset();
  } catch (err) {
    msg.textContent = `❌ ${err.message}`;
  } finally {
    button.disabled = false;
  }
});
