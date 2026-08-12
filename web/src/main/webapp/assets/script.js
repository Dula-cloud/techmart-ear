async function login() {

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    const login = {
        email:email,
        password:password,
    }

    const loginJSON = JSON.stringify(login);

    const response = await fetch("/techmart-web/login",{
        method:"POST",
        body:loginJSON,
        headers:{
            "Content-Type":"application/json"
        }
    });

    if(response.ok){
        const responseJSON = await response.json();
        if(responseJSON.status){
            window.location.href = responseJSON.redirectUrl || "/techmart-web/views/index.jsp";
        }else{
            console.log(responseJSON.message);
        }
    }

}

async function register() {
   const firstName = document.getElementById("firstName").value;
   const lastName = document.getElementById("lastName").value;
   const email = document.getElementById("email").value;
   const password = document.getElementById("password").value;
   const confirmPassword = document.getElementById("confirmPassword").value;
   const address = document.getElementById("address").value;

   const register = {
       firstName:firstName,
       lastName : lastName,
       email: email,
       password: password,
       confirmPassword : confirmPassword,
       address:address,
   }

   const registerJSON = JSON.stringify(register);

   const response = await fetch("/techmart-web/register",{
       method:"POST",
       body:registerJSON,
       headers:{
           "Content-Type":"application/json"
       }
   });


   if(response.ok){
       const responseJSON = await response.json();
       if(responseJSON.status){
           console.log(responseJSON.message);
       }else{
           console.log(responseJSON.message);
       }
   }

}

async function addProduct(){
    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;
    const price = document.getElementById("price").value;
    const qty = document.getElementById("qty").value;

    const product = {
        title:title,
        description:description,
        price:price,
        qty:qty,
    }

    const productJSON = JSON.stringify(product);

    const response = await fetch("/techmart-web/add-product",{
        method:"POST",
        body:productJSON,
        headers:{
            "Content-Type":"application/json"
        }
    });

    if(response.ok){
        const responseJSON = await response.json();
        console.log(responseJSON);
    }

}

async function addToCart(productId, qty) {
    const payload = {
        productId: productId.toString(),
        qty: qty.toString()
    };

    const response = await fetch("/techmart-web/add-to-cart", {
        method: "POST",
        body: JSON.stringify(payload),
        headers: {
            "Content-Type": "application/json"
        }
    });

    if (response.ok) {
        const responseJSON = await response.json();
        if (responseJSON.status) {
            alert(responseJSON.message);
        } else {
            alert("Failed to add to cart: " + responseJSON.message);
        }
    }
}

async function checkout() {
    const response = await fetch("/techmart-web/checkout", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        }
    });

    if (response.ok) {
        const responseJSON = await response.json();
        if (responseJSON.status) {
            alert(responseJSON.message);
            window.location.href = responseJSON.redirectUrl;
        } else {
            alert("Checkout error: " + responseJSON.message);
        }
    }
}

async function loadStats() {
    try {
        const response = await fetch("/techmart-web/stats");
        if (response.ok) {
            const stats = await response.json();
            const totalOrdersElem = document.getElementById("statsTotalOrders");
            if(totalOrdersElem) totalOrdersElem.innerText = stats.totalOrders;
            
            const totalUsersElem = document.getElementById("statsTotalUsers");
            if(totalUsersElem) totalUsersElem.innerText = stats.totalUsers;

            const totalProductsElem = document.getElementById("statsTotalProducts");
            if(totalProductsElem) totalProductsElem.innerText = stats.totalProducts;
            
            const lastAsyncTimeElem = document.getElementById("statsLastAsyncTime");
            if(lastAsyncTimeElem) lastAsyncTimeElem.innerText = stats.lastAsyncTimeMs + " ms";
        }
    } catch (e) {
        console.error("Failed to load stats", e);
    }
}