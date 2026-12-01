.class public final synthetic Lc/d/b/a/e/a/hs;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/js;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/js;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hs;->b:Lc/d/b/a/e/a/js;

    iput-object p2, p0, Lc/d/b/a/e/a/hs;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/hs;->b:Lc/d/b/a/e/a/js;

    iget-object v1, p0, Lc/d/b/a/e/a/hs;->c:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/js;->a:Lc/d/b/a/e/a/gs;

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/gs;->a:Lc/d/b/a/e/a/ir;

    check-cast v0, Lc/d/b/a/e/a/bs;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/bs;->n:Lc/d/b/a/e/a/pr;

    if-nez v0, :cond_0

    const-string v0, "Unable to pass GMSG, no AdWebViewClient for AdWebView!"

    .line 4
    invoke-static {v0}, Lb/v/c;->n1(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/pr;->a(Landroid/net/Uri;)V

    :goto_0
    return-void
.end method
