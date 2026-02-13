// Auto scroll
const chatBody = document.getElementById("chatBody");
if (chatBody) {
    chatBody.scrollTop = chatBody.scrollHeight;
}

// Delete message
document.querySelectorAll(".delete-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        fetch(`/chat/${btn.dataset.id}`, { method: "DELETE" })
            .then(() => location.reload());
    });
});

// Dark mode
const toggle = document.getElementById("darkToggle");
if (localStorage.getItem("dark") === "on") {
    document.documentElement.classList.add("dark-mode");
}
toggle?.addEventListener("click", () => {
    document.documentElement.classList.toggle("dark-mode");
    localStorage.setItem(
        "dark",
        document.documentElement.classList.contains("dark-mode") ? "on" : "off"
    );
});
