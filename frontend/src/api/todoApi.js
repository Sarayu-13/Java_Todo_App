// legacy: var instead of const
var BASE = '/api/todos';

// legacy: .then() chains instead of async/await; string concatenation instead of template literals
export function fetchTodos() {
  return fetch(BASE).then(function(res) {
    if (!res.ok) throw new Error('Failed to fetch todos');
    return res.json();
  });
}

export function createTodo(title) {
  return fetch(BASE, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    // legacy: object with explicit key:value instead of shorthand { title, completed }
    body: JSON.stringify({ title: title, completed: false }),
  }).then(function(res) {
    if (!res.ok) throw new Error('Failed to create todo');
    return res.json();
  });
}

export function updateTodo(id, patch) {
  // legacy: string concatenation instead of template literal
  return fetch(BASE + '/' + id, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(patch),
  }).then(function(res) {
    if (!res.ok) throw new Error('Failed to update todo');
    return res.json();
  });
}

export function deleteTodo(id) {
  return fetch(BASE + '/' + id, { method: 'DELETE' }).then(function(res) {
    if (!res.ok) throw new Error('Failed to delete todo');
  });
}
