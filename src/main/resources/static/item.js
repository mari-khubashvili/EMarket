const id = window.location.pathname.split("/").pop();

fetch(`/api/market/${id}`)
    .then(res => res.json())
    .then(item => {
        document.querySelector(".price").innerText =
            item.price + "$";

        document.querySelector(".description").innerText =
            item.description;

        document.querySelector("img").src =
            item.photoUrl;

        document.querySelector(".name p").innerText =
            item.name;
    });