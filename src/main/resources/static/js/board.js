// js/board.js
async function renderBoard() {
  const wrap = document.getElementById('boardCols');
  let orders;
  try {
    orders = await api('/api/orders');
  } catch (err) {
    wrap.textContent = `❌ ${err.message}`;
    return;
  }
  wrap.innerHTML = '';

  Object.entries(STATUSES).forEach(([status, label]) => {
    const col = document.createElement('div');
    col.className = 'col';
    col.innerHTML = `<strong>${label}</strong>`;

    orders
      .filter((order) => order.status === status)
      .forEach((order) => {
        const card = document.createElement('div');
        card.className = 'order-card';
        const car = `${order.brand} ${order.model} (${order.registrationNumber})`;
        card.innerHTML = `<div><strong>${escapeHtml(order.accessCode)}</strong> • ${escapeHtml(car)}</div><div>${escapeHtml(order.faultDescription)}</div>`;

        const select = document.createElement('select');
        Object.entries(STATUSES).forEach(([value, text]) => {
          select.add(new Option(text, value, value === order.status, value === order.status));
        });

        select.addEventListener('change', async () => {
          select.disabled = true;
          try {
            await api(`/api/orders/${order.id}/status`, 'PATCH', { status: select.value });
          } catch (err) {
            alert(err.message);
          }
          renderBoard();
        });

        card.append(select);
        col.append(card);
      });

    wrap.append(col);
  });
}

renderBoard();
