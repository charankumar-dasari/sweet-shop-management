const AUTH_API = "http://localhost:8080/api/auth";
const SWEET_API = "http://localhost:8080/api/sweets";

/* AUTH */
function register() {
 fetch(`${AUTH_API}/register`, {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ username: username.value, password: password.value })
 }).then(r => r.text()).then(d => msg.innerText = d);
}

function login() {
 fetch(`${AUTH_API}/login`, {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ username: username.value, password: password.value })
 }).then(r => r.json()).then(d => {
  if (d.status === "SUCCESS") {
   localStorage.setItem("role", d.role);
   localStorage.setItem("username", username.value);
   window.location = "dashboard.html";
  } else {
   msg.innerText = "Invalid credentials";
  }
 });
}

function logout() {
 localStorage.clear();
 window.location = "auth.html";
}

/* SWEETS */
function loadSweets() {
 fetch(SWEET_API)
  .then(r => r.json())
  .then(data => {
   list.innerHTML = "";
   const role = localStorage.getItem("role");

   data.forEach(s => {
    list.innerHTML += `
    <div class="col-md-4">
     <div class="card mb-3 shadow">
      <div class="card-body">
       <h5>${s.name}</h5>
       <p>₹${s.price} | Qty: ${s.quantity}</p>

       ${
        role === "USER"
        ? `<button class="btn btn-success btn-sm"
             ${s.quantity <= 0 ? "disabled" : ""}
             onclick="buy(${s.id})">Buy</button>`
        : ""
       }

       ${
        role === "ADMIN"
        ? `<button class="btn btn-warning btn-sm ms-2"
             onclick='editSweet(${JSON.stringify(s)})'>Edit</button>
           <button class="btn btn-danger btn-sm ms-2"
             onclick="del(${s.id})">Delete</button>`
        : ""
       }
      </div>
     </div>
    </div>`;
   });
  });
}

function buy(id) {
 const username = localStorage.getItem("username");
 if (!username) {
  alert("Please login again");
  return;
 }

 fetch(`${SWEET_API}/${id}/buy/${username}`, { method: "POST" })
  .then(() => {
   loadSweets();
   loadOrders();
  });
}

/* ADMIN CRUD */
function saveSweet() {
 const s = {
  name: sweetName.value,
  category: sweetCategory.value,
  price: sweetPrice.value,
  quantity: sweetQty.value
 };

 if (sweetId.value) {
  fetch(`${SWEET_API}/${sweetId.value}`, {
   method: "PUT",
   headers: { "Content-Type": "application/json" },
   body: JSON.stringify(s)
  }).then(clearForm).then(loadSweets);
 } else {
  fetch(SWEET_API, {
   method: "POST",
   headers: { "Content-Type": "application/json" },
   body: JSON.stringify(s)
  }).then(clearForm).then(loadSweets);
 }
}

function editSweet(s) {
 sweetId.value = s.id;
 sweetName.value = s.name;
 sweetCategory.value = s.category;
 sweetPrice.value = s.price;
 sweetQty.value = s.quantity;
}

function del(id) {
 fetch(`${SWEET_API}/${id}`, { method: "DELETE" }).then(loadSweets);
}

function clearForm() {
 sweetId.value = "";
 sweetName.value = "";
 sweetCategory.value = "";
 sweetPrice.value = "";
 sweetQty.value = "";
}

/* ORDERS (USER ONLY) */
function loadOrders() {
 const u = localStorage.getItem("username");
 fetch(`http://localhost:8080/api/orders/${u}`)
  .then(r => r.json())
  .then(data => {
   orders.innerHTML = "";
   data.forEach(o => {
    orders.innerHTML += `
     <li class="list-group-item">
      ${o.sweetName} - ₹${o.price}
      <br><small>${o.orderDate}</small>
     </li>`;
   });
  });
}
