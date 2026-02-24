let cart = [];
let username = "";

function login(){
    username = document.getElementById("username").value;
    alert("Usuário logado: "+username);
}

function add(name, price){
    cart.push({name, price, quantity:1});
    updateCart();
}

function updateCart(){
    const cartItems = document.getElementById("cartItems");
    cartItems.innerHTML = "";
    cart.forEach((item,index)=>{
        const li = document.createElement("li");
        li.innerHTML = `${item.name} - R$ ${item.price.toFixed(2)} x${item.quantity}`;
        cartItems.appendChild(li);
    });
}

function checkout(){
    fetch(`http://localhost:8080/cart/checkout?username=${username}`,{
        method:"POST",
        headers:{"Content-Type":"application/json"},
        body:JSON.stringify(cart)
    })
    .then(res=>res.text())
    .then(data=>{
        alert(data);
        cart=[];
        updateCart();
    });
}
