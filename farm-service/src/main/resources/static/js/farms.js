document.addEventListener("DOMContentLoaded", function () {

    calculateTotalArea();

});


/* ================================= */
/* CALCULATE TOTAL AREA */
/* ================================= */

function calculateTotalArea() {

    const areaElements =
        document.querySelectorAll(".detail strong");

    let total = 0;

    document.querySelectorAll(".farm-card")
        .forEach(function (card) {

            const areaText =
                card.querySelector(".detail strong");

            if (areaText) {

                const value =
                    parseFloat(areaText.innerText);

                if (!isNaN(value)) {
                    total += value;
                }
            }

        });

    const totalArea =
        document.getElementById("totalArea");

    if (totalArea) {

        totalArea.innerText =
            total.toFixed(2);

    }
}


/* ================================= */
/* VIEW FARM */
/* ================================= */

function viewFarm(button) {

    const id =
        button.getAttribute("data-id");

    fetch("/api/farms/" + id)

        .then(function (response) {

            if (!response.ok) {
                throw new Error("Farm not found");
            }

            return response.json();

        })

        .then(function (farm) {

            document.getElementById(
                "modalFarmName"
            ).innerText =
                farm.farmName;

            document.getElementById(
                "modalContent"
            ).innerHTML = `

                <div class="modal-details">

                    <div class="modal-row">
                        <span>📍 Location</span>
                        <strong>${farm.location}</strong>
                    </div>

                    <div class="modal-row">
                        <span>📐 Area</span>
                        <strong>${farm.area} Acres</strong>
                    </div>

                    <div class="modal-row">
                        <span>🌍 Soil Type</span>
                        <strong>${farm.soilType}</strong>
                    </div>

                    <div class="modal-row">
                        <span>🌱 Crop</span>
                        <strong>${farm.cropName}</strong>
                    </div>

                    <div class="modal-row">
                        <span>💧 Irrigation</span>
                        <strong>${farm.irrigationType}</strong>
                    </div>

                    <div class="modal-row">
                        <span>🆔 Farm ID</span>
                        <strong>${farm.id}</strong>
                    </div>

                </div>
            `;

            document.getElementById(
                "farmModal"
            ).classList.add("show");

        })

        .catch(function (error) {

            document.getElementById(
                "modalFarmName"
            ).innerText = "Error";

            document.getElementById(
                "modalContent"
            ).innerHTML = `
                <div class="empty-state">
                    ❌ Unable to load farm details.
                </div>
            `;

            document.getElementById(
                "farmModal"
            ).classList.add("show");

        });
}


/* ================================= */
/* CLOSE MODAL */
/* ================================= */

function closeFarmModal() {

    document.getElementById(
        "farmModal"
    ).classList.remove("show");

}


/* ================================= */
/* CLOSE WHEN CLICK OUTSIDE */
/* ================================= */

document.addEventListener(
    "click",
    function (event) {

        const modal =
            document.getElementById("farmModal");

        if (event.target === modal) {

            closeFarmModal();

        }

    }
);


/* ================================= */
/* DELETE CONFIRMATION */
/* ================================= */

function confirmDelete(event, link) {

    event.preventDefault();

    const result =
        window.confirm(
            "Are you sure you want to delete this farm?"
        );

    if (result) {

        window.location.href =
            link.href;

    }

    return false;
}