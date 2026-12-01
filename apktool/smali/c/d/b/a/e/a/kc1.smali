.class public final synthetic Lc/d/b/a/e/a/kc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/lc1;

.field public final c:Lc/d/b/a/e/a/xr2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lc1;Lc/d/b/a/e/a/xr2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kc1;->b:Lc/d/b/a/e/a/lc1;

    iput-object p2, p0, Lc/d/b/a/e/a/kc1;->c:Lc/d/b/a/e/a/xr2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/kc1;->b:Lc/d/b/a/e/a/lc1;

    iget-object v1, p0, Lc/d/b/a/e/a/kc1;->c:Lc/d/b/a/e/a/xr2;

    iget-object v0, v0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/m21;->Q(Lc/d/b/a/e/a/xr2;)V

    return-void
.end method
