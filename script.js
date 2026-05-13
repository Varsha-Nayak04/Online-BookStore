

let books = [];


const booksContainer =
document.getElementById("booksContainer");

const cartContainer =
document.getElementById("cartContainer");

const searchInput =
document.getElementById("searchInput");




async function fetchBooks(){

    try{

        const response = await fetch(
            "http://localhost:8080/books"
        );

        books = await response.json();

        displayBooks(books);

    }

    catch(error){

        console.log(
            "Error fetching books:",
            error
        );

    }

}




function displayBooks(bookArray){

    if(!booksContainer) return;

    booksContainer.innerHTML = "";

    bookArray.forEach(book => {

        booksContainer.innerHTML += `

            <div class="book-card">

               <img src="${book.image}">

                <h3>${book.title}</h3>

                <p>${book.author}</p>

                <h4>₹${book.price}</h4>

                <button
                    onclick="addToCart(${book.id})"
                >
                    Add to Cart
                </button>

            </div>

        `;
    });

}




if(searchInput){

    searchInput.addEventListener("input", () => {

        const value =
        searchInput.value.toLowerCase();

        const filteredBooks =

        books.filter(book =>

            book.title
            .toLowerCase()
            .includes(value)

        );

        displayBooks(filteredBooks);

    });

}




async function addToCart(id){

    const selectedBook =

    books.find(book => book.id === id);

    const cartItem = {

        id: selectedBook.id,

        title: selectedBook.title,

        price: selectedBook.price,

        quantity: 1

    };

    await fetch(

        "http://localhost:8080/cart",

        {

            method: "POST",

            headers: {

                "Content-Type": "application/json"

            },

            body: JSON.stringify(cartItem)

        }

    );

    alert("Book added to cart!");

}




async function displayCart(){

    if(!cartContainer) return;

    const response = await fetch(
        "http://localhost:8080/cart"
    );

    const cart = await response.json();

    cartContainer.innerHTML = "";

    let total = 0;

    if(cart.length === 0){

        cartContainer.innerHTML =
        "<h2>Your cart is empty.</h2>";

    }

    cart.forEach(item => {

        total += item.price * item.quantity;

        cartContainer.innerHTML += `

            <div class="cart-item">

                <div class="cart-info">

                    <h3>${item.title}</h3>

                    <h4>
                        ₹${item.price}
                    </h4>

                    <p>
                        Quantity:
                        ${item.quantity}
                    </p>

                </div>

                <button
                    class="remove-btn"
                    onclick="removeFromCart(${item.id})"
                >
                    Remove
                </button>

            </div>

        `;
    });

    const totalPrice =
    document.getElementById("totalPrice");

    if(totalPrice){

        totalPrice.innerText =
        "Total: ₹" + total;

    }

}








async function removeFromCart(id){

    await fetch(

        `http://localhost:8080/cart/${id}`,

        {

            method: "DELETE"

        }

    );

    displayCart();

}




async function checkout(){

    await fetch(

        "http://localhost:8080/checkout",

        {
            method: "POST"
        }

    );

    window.location.href =
    "checkout.html";

}




fetchBooks();

displayCart();