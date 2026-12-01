.class public final Lc/d/b/a/e/a/jc;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/nb;

.field public b:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ob;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/jc;->a:Lc/d/b/a/e/a/nb;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/dn;

    invoke-direct {v0}, Lc/d/b/a/e/a/dn;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    iget-object v1, p0, Lc/d/b/a/e/a/jc;->a:Lc/d/b/a/e/a/nb;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/nb;->b(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/hb;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/fc;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/fc;-><init>(Lc/d/b/a/e/a/dn;)V

    new-instance v3, Lc/d/b/a/e/a/gc;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/gc;-><init>(Lc/d/b/a/e/a/dn;)V

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    :cond_0
    return-void
.end method
