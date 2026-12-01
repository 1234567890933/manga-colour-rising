.class public final Lc/d/b/a/e/a/h01;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Z

.field public final synthetic b:Lc/d/b/a/e/a/kv0;

.field public final synthetic c:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/i01;Lc/d/b/a/e/a/kv0;Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p2, p0, Lc/d/b/a/e/a/h01;->b:Lc/d/b/a/e/a/kv0;

    iput-object p3, p0, Lc/d/b/a/e/a/h01;->c:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/h01;->a:Z

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 7

    iget-boolean v0, p0, Lc/d/b/a/e/a/h01;->a:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/h01;->b:Lc/d/b/a/e/a/kv0;

    iget-object v0, v0, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/i01;->c(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    new-instance v0, Lc/d/b/a/e/a/xr2;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-string v4, "undefined"

    move-object v1, v0

    move v2, p1

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/xr2;-><init>(ILjava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xr2;Landroid/os/IBinder;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/h01;->b(Lc/d/b/a/e/a/xr2;)V

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/xr2;)V
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->b3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x3

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/h01;->c:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/lv0;

    invoke-direct {v2, v1, p1}, Lc/d/b/a/e/a/lv0;-><init>(ILc/d/b/a/e/a/xr2;)V

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method
