// js/storage.js
const STATUSES = ['Przyjęte', 'W trakcie', 'Czeka na części', 'Gotowe do odbioru'];
const STORAGE_KEY = 'autofix_orders';

function loadOrders() {
  return JSON.parse(localStorage.getItem(STORAGE_KEY) || '[]');
}

function saveOrders(orders) {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(orders));
}

function generateCode() {
  return 'AFX-' + Math.floor(10000 + Math.random() * 90000);
}