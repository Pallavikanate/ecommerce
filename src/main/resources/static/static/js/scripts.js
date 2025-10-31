// ===== script.js =====

// Example: alert when login button clicked
document.addEventListener("DOMContentLoaded", () => {
  const btn = document.querySelector("button");
  if (btn) {
    btn.addEventListener("click", () => {
      console.log("Login button clicked");
    });
  }
});
