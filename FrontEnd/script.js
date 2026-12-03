
const url = "http://localhost:9999";

function getStudentData() {
    return {
        id: Number(document.getElementById("id").value),
        name: document.getElementById("name").value,
        department: document.getElementById("department").value,
        age: Number(document.getElementById("age").value)
    };
}

async function addStudent() {

    const student = getStudentData();

    try {
        const response = await fetch(url + "/add", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(student)
        });

        const data = await response.json();

        document.getElementById("result").textContent =
            JSON.stringify(data, null, 4);

    } catch (error) {
        document.getElementById("result").textContent = error.message;
    }
}

async function getStudent() {

    const id = document.getElementById("id").value;

    if (!id) {
        alert("Please enter Student ID");
        return;
    }

    try {
        const response = await fetch(url + "/getid/" + id);

        const data = await response.json();

        if (!response.ok) {
            throw new Error("Student not found");
        }

        document.getElementById("name").value = data.name;
        document.getElementById("department").value = data.department;
        document.getElementById("age").value = data.age;

        document.getElementById("result").textContent =
            JSON.stringify(data, null, 4);

    } catch (error) {
        document.getElementById("result").textContent = error.message;
    }
}

async function updateStudent() {

    const id = document.getElementById("id").value;

    if (!id) {
        alert("Please enter Student ID");
        return;
    }

    const student = {
        name: document.getElementById("name").value,
        department: document.getElementById("department").value,
        age: Number(document.getElementById("age").value)
    };

    try {
        const response = await fetch(url + "/update/" + id, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(student)
        });

        const data = await response.json();

        document.getElementById("result").textContent =
            JSON.stringify(data, null, 4);

    } catch (error) {
        document.getElementById("result").textContent = error.message;
    }
}
