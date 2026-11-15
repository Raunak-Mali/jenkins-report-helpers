def call(List<String> headers, String rowsHtml, String fallbackText) {
    def headerCells = headers.collect { "<th>${it}</th>" }.join('')
    def body = rowsHtml?.trim() ? rowsHtml : "<tr><td colspan=\"${headers.size()}\">${fallbackText}</td></tr>"
    return """<table border="1" cellpadding="4" cellspacing="0" style="border-collapse:collapse;font-family:sans-serif;font-size:13px;">
<tr style="background:#eee;">${headerCells}</tr>
${body}
</table>"""
}
