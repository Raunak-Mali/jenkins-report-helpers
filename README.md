# jenkins-report-helpers

Jenkins global shared library — reusable `emailext` HTML-report helpers.

Usage in a Jenkinsfile:

```groovy
@Library('jenkins-report-helpers') _

emailext to: '$DEFAULT_RECIPIENTS', subject: "...",
         mimeType: 'text/html',
         body: wrapEmailHtml("""
<p>...</p>
${buildReportTable(['Severity','Location','Message'], someSummaryHtml, '(no findings)')}
""")
```

Requires registering this repo in Jenkins: **Manage Jenkins → System → Global Trusted Pipeline Libraries**, name `jenkins-report-helpers`, default version `main`.
