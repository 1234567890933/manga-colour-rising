.class public final Lc/d/b/a/e/a/et0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j70;
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/u40;


# instance fields
.field public final b:Lc/d/b/a/e/a/lk1;

.field public final c:Lc/d/b/a/e/a/mk1;

.field public final d:Lc/d/b/a/e/a/em;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lk1;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/em;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/et0;->b:Lc/d/b/a/e/a/lk1;

    iput-object p2, p0, Lc/d/b/a/e/a/et0;->c:Lc/d/b/a/e/a/mk1;

    iput-object p3, p0, Lc/d/b/a/e/a/et0;->d:Lc/d/b/a/e/a/em;

    return-void
.end method


# virtual methods
.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/et0;->b:Lc/d/b/a/e/a/lk1;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "action"

    const-string v3, "ftl"

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget v1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    .line 3
    iget-object v2, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object p1, p1, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v1, "ed"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Lc/d/b/a/e/a/et0;->c:Lc/d/b/a/e/a/mk1;

    iget-object v0, p0, Lc/d/b/a/e/a/et0;->b:Lc/d/b/a/e/a/lk1;

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final R(Lc/d/b/a/e/a/hg1;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/et0;->b:Lc/d/b/a/e/a/lk1;

    iget-object v1, p0, Lc/d/b/a/e/a/et0;->d:Lc/d/b/a/e/a/em;

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/lk1;->d(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/em;)Lc/d/b/a/e/a/lk1;

    return-void
.end method

.method public final m()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/et0;->c:Lc/d/b/a/e/a/mk1;

    iget-object v1, p0, Lc/d/b/a/e/a/et0;->b:Lc/d/b/a/e/a/lk1;

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "action"

    const-string v4, "loaded"

    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final z0(Lc/d/b/a/e/a/xh;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/et0;->b:Lc/d/b/a/e/a/lk1;

    iget-object p1, p1, Lc/d/b/a/e/a/xh;->b:Landroid/os/Bundle;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "cnt"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    const-string v3, "network_coarse"

    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const-string v1, "gnt"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v0, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    const-string v1, "network_fine"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method
