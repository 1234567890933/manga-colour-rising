.class public final Lc/d/b/a/e/a/in2;
.super Lc/d/b/a/a/v/e;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/a/v/e<",
        "Lc/d/b/a/e/a/ln2;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V
    .locals 6

    invoke-static {p1}, Lc/d/b/a/e/a/li;->a(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v1

    const/16 v3, 0x7b

    move-object v0, p0

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/a/v/e;-><init>(Landroid/content/Context;Landroid/os/Looper;ILc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.cache.ICacheService"

    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/ln2;

    if-eqz v1, :cond_1

    move-object p1, v0

    check-cast p1, Lc/d/b/a/e/a/ln2;

    goto :goto_0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/ln2;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ln2;-><init>(Landroid/os/IBinder;)V

    move-object p1, v0

    :goto_0
    return-object p1
.end method

.method public final d()[Lc/d/b/a/b/c;
    .locals 1

    sget-object v0, Lc/d/b/a/a/c0;->b:[Lc/d/b/a/b/c;

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.cache.ICacheService"

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.android.gms.ads.service.CACHE"

    return-object v0
.end method

.method public final p()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lc/d/b/a/b/i/b;->t:Lc/d/b/a/b/i/z;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lc/d/b/a/b/i/z;->c:[Lc/d/b/a/b/c;

    .line 2
    :goto_0
    sget-object v1, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    sget-object v1, Lc/d/b/a/a/c0;->a:Lc/d/b/a/b/c;

    if-eqz v0, :cond_1

    .line 5
    array-length v3, v0

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    move v4, v2

    :goto_2
    const/4 v5, 0x1

    if-ge v4, v3, :cond_3

    aget-object v6, v0, v4

    invoke-static {v6, v1}, Lb/v/c;->w(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    if-ltz v4, :cond_3

    move v0, v5

    goto :goto_3

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_3
    move v0, v2

    :goto_3
    if-eqz v0, :cond_4

    return v5

    :cond_4
    return v2
.end method
