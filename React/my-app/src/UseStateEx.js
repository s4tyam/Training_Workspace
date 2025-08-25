import React, { useState } from 'react'

const UseStateEx = () => {
    const [clr, setClr] = useState("gold");

    
  return (
    <div>
        <h1>My name is <font color = {clr}>Satyam</font> Kumar</h1>
        <button onClick={()=> setClr("blue")}>Blue</button>
        <button onClick={() => setClr("red")}>Red</button>
    </div>
  )
}

export default UseStateEx