let page = 0;

async function loadItems() {
    try {
        const res = await fetch(`/api/market?page=${page}`);

        if (!res.ok) throw new Error(`HTTP error! Status: ${res.status}`);

        const items = await res.json();

        const container = document.querySelector(".body");
        container.innerHTML = "";

        if (items.length === 0) {
            container.innerHTML = "<p>No items found.</p>";
            return;
        }

      items.forEach(item => {
          container.innerHTML += `
              <div class="itemInfo" onclick="openItem(${item.id})">
                  <img src="${item.photoUrl || ''}" alt="${item.name}"
                       style="width:150px;height:150px;object-fit:cover;">
                  <p class="itemName">${item.name}</p>
                  <p class="itemPrice">${item.price}$</p>
              </div>
          `;
      });


        document.querySelector(".pageNumb").innerText = page + 1;

    } catch (error) {
        console.error("Error fetching data:", error);
        document.querySelector(".body").innerHTML =
            `<p style="color:red; text-align:center;">Failed to load items</p>`;
    }
}

function nextPage() {
    page++;
    loadItems();
}

function prevPage() {
    if (page > 0) {
        page--;
        loadItems();
    }
}
function openItem(id) {
    window.location.href = `/market/${id}`;
}
function openAddItem() {
    window.location.href = `/market/add`;
}



document.addEventListener("DOMContentLoaded", loadItems);

