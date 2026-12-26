def call(String innerHtml, String status = 'info') {
    def theme = [
        start  : ['#1E6FD9', 'BUILD STARTED'],
        success: ['#1E8E3E', 'BUILD SUCCESS'],
        failure: ['#D93025', 'BUILD FAILED'],
        info   : ['#555555', ''],
    ]
    def (accent, label) = theme.get(status, theme['info'])
    def header = label ? """<div style="padding:20px 24px 10px 24px;">
<table cellpadding="0" cellspacing="0" border="0"><tr>
<td style="padding-right:12px;"><div style="width:28px;height:28px;border-radius:50%;background:${accent};"></div></td>
<td><span style="font-size:26px;font-weight:bold;color:${accent};">${label}</span></td>
</tr></table>
</div>""" : ''
    return """<html><body style="font-family:Arial,sans-serif;margin:0;padding:0;background:#f4f4f4;">
<div style="max-width:680px;margin:0 auto;background:#ffffff;">
${header}
<div style="padding:0 24px 16px 24px;font-size:13px;color:#333;">
${innerHtml}
</div>
</div>
</body></html>"""
}
