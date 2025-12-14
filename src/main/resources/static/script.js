function calculate(operation) {
    const a = document.getElementById("num1").value;
    const b = document.getElementById("num2").value;

    if (a === "" || b === "") {
        document.getElementById("result").innerText = "Result: Enter both numbers";
        return;
    }

    fetch(`/${operation}?a=${a}&b=${b}`)
        .then(response => response.json())
        .then(data => {
            if (data.error) {
                document.getElementById("result").innerText = "Result: " + data.error;
            } else {
                document.getElementById("result").innerText = "Result: " + data.result;
            }
        })
        .catch(() => {
            document.getElementById("result").innerText = "Result: Server error";
        });
}