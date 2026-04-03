import React from 'react';
import TodoForm from './components/TodoForm';
import TodoList from './components/TodoList';
import { fetchTodos, createTodo, updateTodo, deleteTodo } from './api/todoApi';

// legacy: class component instead of functional component with hooks
class App extends React.Component {
  constructor(props) {
    super(props);
    // legacy: this.state instead of useState
    this.state = {
      todos: [],
      loading: true,
      error: null
    };
    // legacy: manual binding instead of arrow functions
    this.handleAdd = this.handleAdd.bind(this);
    this.handleToggle = this.handleToggle.bind(this);
    this.handleDelete = this.handleDelete.bind(this);
  }

  // legacy: componentDidMount instead of useEffect
  componentDidMount() {
    var self = this;  // legacy: var self = this instead of arrow function
    fetchTodos()
      .then(function(data) {
        self.setState({ todos: data, loading: false });
      })
      .catch(function(err) {
        self.setState({ error: err.message, loading: false });
      });
  }

  handleAdd(title) {
    var self = this;
    createTodo(title)
      .then(function(newTodo) {
        // legacy: concat() instead of spread operator
        var todos = self.state.todos.concat([newTodo]);
        self.setState({ todos: todos });
      })
      .catch(function(err) {
        self.setState({ error: err.message });
      });
  }

  handleToggle(id, patch) {
    var self = this;
    updateTodo(id, patch)
      .then(function(updated) {
        // legacy: function() instead of arrow function inside map
        var todos = self.state.todos.map(function(t) {
          if (t.id === id) {
            return updated;
          }
          return t;
        });
        self.setState({ todos: todos });
      })
      .catch(function(err) {
        self.setState({ error: err.message });
      });
  }

  handleDelete(id) {
    var self = this;
    deleteTodo(id)
      .then(function() {
        // legacy: function() instead of arrow function inside filter
        var todos = self.state.todos.filter(function(t) {
          return t.id !== id;
        });
        self.setState({ todos: todos });
      })
      .catch(function(err) {
        self.setState({ error: err.message });
      });
  }

  render() {
    var self = this;
    var state = this.state;

    return (
      <div className="app-container">
        <h1>Todo App</h1>
        <TodoForm onAdd={self.handleAdd} />
        {state.error && (
          <div className="error-banner">
            {state.error}
            <button onClick={function() { self.setState({ error: null }); }}>x</button>
          </div>
        )}
        {state.loading ? (
          <p className="loading">Loading...</p>
        ) : (
          <TodoList todos={state.todos} onToggle={self.handleToggle} onDelete={self.handleDelete} />
        )}
      </div>
    );
  }
}

export default App;
