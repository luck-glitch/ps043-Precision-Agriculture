const API_URL = "/api/crops";

document.addEventListener("DOMContentLoaded", function () {

    loadCrops();

    document.getElementById("cropForm")
        .addEventListener("submit", addCrop);

});


/* ADD CROP */

async function addCrop(event) {

    event.preventDefault();

    const crop = {

        farmId: Number(document.getElementById("farmId").value),

        cropName: document.getElementById("cropName").value,

        variety: document.getElementById("variety").value,

        sowingDate: document.getElementById("sowingDate").value,

        expectedHarvestDate:
            document.getElementById("expectedHarvestDate").value,

        farmArea: Number(document.getElementById("farmArea").value),

        soilType: document.getElementById("soilType").value,

        growthStage: document.getElementById("growthStage").value

    };

    const message = document.getElementById("message");

    try {

        const response = await axios.post(API_URL, crop);

        message.innerText = "Crop added successfully!";
        message.style.color = "green";

        document.getElementById("cropForm").reset();

        await loadCrops();

    } catch (error) {

        console.error(error);

        message.innerText =
            "Unable to add crop. Check the Farm ID and backend.";

        message.style.color = "red";

    }
}


/* LOAD CROPS */

async function loadCrops() {

    const cropGrid = document.getElementById("cropGrid");

    try {

        const response = await axios.get(API_URL);

        const crops = response.data;

        cropGrid.innerHTML = "";

        if (crops.length === 0) {

            cropGrid.innerHTML = `
                <div class="empty-state">
                    <div class="empty-icon">🌱</div>
                    <h3>No Crops Added Yet</h3>
                    <p>Add your first crop using the form above.</p>
                </div>
            `;

            updateStatistics([]);

            return;
        }

        crops.forEach(function (crop) {

            const card = document.createElement("div");

            card.className = "farm-card";

            card.innerHTML = `

                <div class="farm-card-header">

                    <div class="farm-icon">🌱</div>

                    <div>
                        <h3>${crop.cropName}</h3>
                        <p>Variety: ${crop.variety}</p>
                    </div>

                </div>

                <div class="farm-details">

                    <div class="detail">
                        <span>Farm ID</span>
                        <strong>${crop.farmId}</strong>
                    </div>

                    <div class="detail">
                        <span>Area</span>
                        <strong>${crop.farmArea} Acres</strong>
                    </div>

                    <div class="detail">
                        <span>Soil Type</span>
                        <strong>${crop.soilType}</strong>
                    </div>

                    <div class="detail">
                        <span>Growth Stage</span>
                        <strong>${crop.growthStage}</strong>
                    </div>

                    <div class="detail">
                        <span>Sowing Date</span>
                        <strong>${crop.sowingDate}</strong>
                    </div>

                    <div class="detail">
                        <span>Expected Harvest</span>
                        <strong>${crop.expectedHarvestDate}</strong>
                    </div>

                </div>

                <div class="farm-status">

                    <span class="status">● ${crop.growthStage}</span>

                    <span>Crop ID: ${crop.id}</span>

                </div>

                <div class="farm-actions">

                    <button class="delete-button"
                            onclick="deleteCrop(${crop.id})">
                        🗑 Delete
                    </button>

                </div>

            `;

            cropGrid.appendChild(card);

        });

        updateStatistics(crops);

    } catch (error) {

        console.error(error);

        cropGrid.innerHTML = `
            <div class="empty-state">
                <div class="empty-icon">❌</div>
                <h3>Unable to Load Crops</h3>
                <p>Check whether the Farm Service backend is running.</p>
            </div>
        `;

    }
}


/* UPDATE STATISTICS */

function updateStatistics(crops) {

    document.getElementById("totalCrops").innerText =
        crops.length;

    const growing = crops.filter(function (crop) {
        return crop.growthStage !== "Harvested";
    });

    const harvested = crops.filter(function (crop) {
        return crop.growthStage === "Harvested";
    });

    document.getElementById("growingCrops").innerText =
        growing.length;

    document.getElementById("harvestedCrops").innerText =
        harvested.length;

    const totalArea = crops.reduce(function (total, crop) {
        return total + Number(crop.farmArea || 0);
    }, 0);

    document.getElementById("totalCropArea").innerText =
        totalArea.toFixed(2);

}


/* DELETE CROP */

async function deleteCrop(id) {

    const confirmed = confirm(
        "Are you sure you want to delete this crop?"
    );

    if (!confirmed) {
        return;
    }

    try {

        await axios.delete(API_URL + "/" + id);

        alert("Crop deleted successfully!");

        await loadCrops();

    } catch (error) {

        console.error(error);

        alert("Unable to delete crop.");

    }
}