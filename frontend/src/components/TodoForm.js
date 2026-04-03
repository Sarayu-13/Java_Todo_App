import React from 'react';

// legacy: class component instead of functional component with hooks
class TodoForm extends React.Component {
  constructor(props) {
    super(props);
    // legacy: this.state instead of useState hook
    this.state = { value: '' };
    // legacy: manual binding in constructor instead of arrow functions
    this.handleSubmit = this.handleSubmit.bind(this);
    this.handleChange = this.handleChange.bind(this);
  }

  handleChange(e) {
    this.setState({ value: e.target.value });
  }

  handleSubmit(e) {
    e.preventDefault();
    // legacy: var instead of const
    var trimmed = this.state.value.trim();
    if (trimmed == '') return;  // legacy: == instead of ===, or !trimmed
    this.props.onAdd(trimmed);
    this.setState({ value: '' });
  }

  render() {
    return (
      <form className="todo-form" onSubmit={this.handleSubmit}>
        <input
          type="text"
          placeholder="Add a new task..."
          value={this.state.value}
          onChange={this.handleChange}
        />
        <button type="submit">Add</button>
      </form>
    );
  }
}

export default TodoForm;
