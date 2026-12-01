.class public final synthetic Lc/d/b/a/e/a/ju0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xn2;


# instance fields
.field public final a:Lc/d/b/a/e/a/iq2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/iq2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ju0;->a:Lc/d/b/a/e/a/iq2;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lp2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ju0;->a:Lc/d/b/a/e/a/iq2;

    .line 1
    iget-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v1, 0x0

    iput-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object p1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/np2;

    invoke-static {p1, v0}, Lc/d/b/a/e/a/np2;->G(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/iq2;)V

    return-void
.end method
