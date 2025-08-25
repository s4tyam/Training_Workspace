import React, { Component } from 'react'

export default class HelloState extends Component {
    constructor() {
        super();
        this.state = {
            empname: "sutherland",
            salary: 8000
        }
    };

    handleClick = ()=> {
        this.setState(
            {
                empname: "Satyam Kumar",
                salary: 42500
            }
        )
    }
  render() {
    return (
      <div>
        <h3>This is the Sate using the class, name -- {this.state.empname} and Salary -- {this.state.salary}</h3>
        <button onClick={this.handleClick}>Click on the button to chanage the content of h3</button>
      </div>
    )
  }
}
