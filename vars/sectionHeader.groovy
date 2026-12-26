// Solid-color section title bar, e.g. "SONARQUBE SCAN" / "DAST - FRONTEND" - used before a
// buildReportTable() to match the classic Jenkins email-ext report layout.
def call(String title, String color = '#1E6FD9') {
    return """<div style="background:${color};color:#fff;font-weight:bold;font-size:13px;padding:6px 10px;margin-top:10px;">${title.toUpperCase()}</div>"""
}
