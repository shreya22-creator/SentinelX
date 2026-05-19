async function loadAlerts() {

    try {

        const response = await fetch("http://localhost:8080/alerts");

        const data = await response.json();

        const container = document.getElementById("alertContainer");

        container.innerHTML = "";

        document.getElementById("totalAlerts").innerText = data.length;

        let criticalCount = 0;

        data.forEach(alert => {

            if(alert.severity === "CRITICAL") {
                criticalCount++;
            }

            const card = document.createElement("div");
            card.className = "alert-card";

            card.innerHTML = `
                <div class="alert-title">${alert.message}</div>
                <div><strong>Severity:</strong> ${alert.severity}</div>
                <div class="alert-ip"><strong>IP Address:</strong> ${alert.ip_address}</div>
                <div><strong>Detection Method:</strong> ${alert.detection}</div>
                <div><strong>Prevention Action:</strong> ${alert.prevention}</div>
                <div><strong>Recommendation:</strong> ${alert.recommendation}</div>
            `;

            container.appendChild(card);
        });
 document.getElementById("criticalAlerts").innerText = criticalCount;

    } catch (error) {

        console.error("Error loading alerts:", error);
        alert("Unable to fetch alerts from server");
    }
}
```javascript
async function loadAlerts() {

    try {

        const response = await fetch("http://localhost:8080/alerts");

        const data = await response.json();

        const container = document.getElementById("alertContainer");

        container.innerHTML = "";

        data.forEach(alert => {

            const card = document.createElement("div");
            card.className = "alert-card";

            card.innerHTML = `
                <div class="alert-title">${alert.message}</div>
                <div><strong>Severity:</strong> ${alert.severity}</div>
                <div class="alert-ip"><strong>IP Address:</strong> ${alert.ip_address}</div>
                <div><strong>Detection Method:</strong> ${alert.detection}</div>
                <div><strong>Prevention Action:</strong> ${alert.prevention}</div>
                <div><strong>Recommendation:</strong> ${alert.recommendation}</div>
            ;
           
           container.appendChild(card);
        });

    } catch (error) {

        console.error("Error loading alerts:", error);
    }
}