.class public final Lc/d/b/a/e/a/qm1;
.super Lc/d/b/a/e/a/pm1;
.source ""


# direct methods
.method public constructor <init>(Landroid/webkit/WebView;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetJavaScriptEnabled"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/pm1;-><init>()V

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {v0}, Landroid/webkit/WebSettings;->getJavaScriptEnabled()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 1
    :cond_0
    new-instance v0, Lc/d/b/a/e/a/kn1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/kn1;-><init>(Landroid/webkit/WebView;)V

    iput-object v0, p0, Lc/d/b/a/e/a/pm1;->a:Lc/d/b/a/e/a/kn1;

    return-void
.end method
