.class public final Lc/d/b/a/e/a/nn2;
.super Lc/d/b/a/e/a/dn;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/dn<",
        "Lc/d/b/a/e/a/wn2;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lc/d/b/a/e/a/un2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/un2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/nn2;->c:Lc/d/b/a/e/a/un2;

    invoke-direct {p0}, Lc/d/b/a/e/a/dn;-><init>()V

    return-void
.end method


# virtual methods
.method public final cancel(Z)Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/nn2;->c:Lc/d/b/a/e/a/un2;

    invoke-static {v0}, Lc/d/b/a/e/a/un2;->a(Lc/d/b/a/e/a/un2;)V

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ur1;->cancel(Z)Z

    move-result p1

    return p1
.end method
