def call(String innerHtml, String status = 'info') {
    def theme = [
        start  : ['#1E6FD9', '#EAF2FD', 'STARTED'],
        success: ['#1E8E3E', '#EAF7EE', 'SUCCESS'],
        failure: ['#D93025', '#FDEAEA', 'FAILED'],
        info   : ['#555555', '#F5F5F5', ''],
    ]
    def (accent, bg, label) = theme.get(status, theme['info'])
    def banner = label ? """<div style="background:${bg};border-left:6px solid ${accent};padding:10px 16px;margin-bottom:16px;font-family:Arial,sans-serif;font-weight:bold;color:${accent};">${label}</div>""" : ''
    return """<html><body style="font-family:Arial,sans-serif;">${banner}${innerHtml}</body></html>"""
}
