import React from 'react';

// legacy: class component instead of functional component
class TodoList extends React.Component {
  constructor(props) {
    super(props);
    // legacy: manual binding in constructor
    this.handleToggle = this.handleToggle.bind(this);
    this.handleDelete = this.handleDelete.bind(this);
  }

  handleToggle(todo) {
    // legacy: Object.assign instead of spread operator
    var updated = Object.assign({}, todo, { completed: !todo.completed });
    this.props.onToggle(todo.id, updated);
  }

  handleDelete(id) {
    this.props.onDelete(id);
  }

  render() {
    // legacy: var self = this instead of arrow functions
    var self = this;
    var todos = this.props.todos;

    if (todos.length === 0) {
      return <p className="empty-state">No tasks yet. Add one above.</p>;
    }

    // legacy: old-style .map with function() instead of arrow function
    return (
      <ul className="todo-list">
        {todos.map(function(todo) {
          return (
            // legacy: string concatenation instead of template literal for className
            <li key={todo.id} className={'todo-item' + (todo.completed ? ' completed' : '')}>
              <input
                type="checkbox"
                checked={todo.completed}
                onChange={function() { self.handleToggle(todo); }}
              />
              <span className="todo-title">{todo.title}</span>
              <button className="delete-btn" onClick={function() { self.handleDelete(todo.id); }}>Delete</button>
            </li>
          );
        })}
      </ul>
    );
  }
}

export default TodoList;
