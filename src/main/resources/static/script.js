async function loadQuote() {
    try {
        const response = await fetch('/api/quotes/random');
        const quote = await response.json();
        document.getElementById('quoteText').textContent = `"${quote.text}"`;
        document.getElementById('quoteAuthor').textContent = `— ${quote.author}`;
    } catch (err) {
        document.getElementById('quoteText').textContent = "Error loading quote!";
        document.getElementById('quoteAuthor').textContent = "";
    }
}

// Load one when page opens
loadQuote();
