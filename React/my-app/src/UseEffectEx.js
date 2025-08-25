import React, { useEffect, useState } from 'react'

const UseEffectEx = () => {
    const [count, setCount] = useState(0);

    useEffect(()=>{
        console.log("Satyam");
        setTimeout(() => {
            setCount(count + 10);
        }, 3000);
    }, []);
  return (
    <div>
        <h1>Count: {count}</h1>
    </div>
  )
}

export default UseEffectEx