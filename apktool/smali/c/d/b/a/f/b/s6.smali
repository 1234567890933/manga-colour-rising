.class public final Lc/d/b/a/f/b/s6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/y9;


# instance fields
.field public final synthetic a:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/s6;->a:Lc/d/b/a/f/b/e6;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/f/b/s6;->a:Lc/d/b/a/f/b/e6;

    const-string v0, "auto"

    const-string v1, "_err"

    invoke-virtual {p1, v0, v1, p2}, Lc/d/b/a/f/b/e6;->H(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/f/b/s6;->a:Lc/d/b/a/f/b/e6;

    .line 1
    iget-object p1, p1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {p1}, Lc/d/b/a/f/b/w4;->g()V

    const/4 p1, 0x0

    throw p1
.end method
