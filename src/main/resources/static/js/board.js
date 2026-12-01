// js/board.js
function renderBoard() {
  const orders = loadOrders();
  const wrap = document.getElementById('boardCols');
  wrap.innerHTML = '';

  STATUSES.forEach((status) => {
    const col = document.createElement('div');
    col.className = 'col';
    col.innerHTML = `<strong>${status}</strong>`;

    orders
      .filter((order) => order.status === status)
      .forEach((order) => {
        const card = document.createElement('div');
        card.className = 'order-card';
        card.innerHTML = `<div><strong>${order.code}</strong> • ${order.car}</div><div>${order.issue}</div>`;

        const select = document.createElement('select');
        STATUSES.forEach((opt) => {
          select.add(new Option(opt, opt, opt === order.status, opt === order.status));
        });

        select.addEventListener('change', () => {
          order.status = select.value;
          saveOrders(orders);
          renderBoard();
        });

        card.append(select);
        col.append(card);
      });

    wrap.append(col);
  });
}

renderBoard();