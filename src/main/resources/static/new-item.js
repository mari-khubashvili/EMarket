document.querySelector("button").addEventListener("click", async function (e) {
    e.preventDefault();

    const title = document.querySelector('input[name="title"]').value;
    const price = document.querySelector('input[name="price"]').value;
    const description = document.querySelector('.descriptionInput').value;
    const photoUrl = document.querySelector('input[name="photoUrl"]').value;

    const item = {
        name: title,
        price: price,
        description: description,
        photoUrl: photoUrl
    };

    const response = await fetch("/api/market/add", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(item)
    });

    if (response.ok) {
        alert("Item added successfully!");
        window.location.href = "/market";
    } else {
        alert("Error adding item");
    }
});