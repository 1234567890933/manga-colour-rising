.class public final synthetic Lc/d/b/a/e/a/r71;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hs1;


# instance fields
.field public final a:Lc/d/b/a/e/a/u71;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/util/List;

.field public final d:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/u71;Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/r71;->a:Lc/d/b/a/e/a/u71;

    iput-object p2, p0, Lc/d/b/a/e/a/r71;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/r71;->c:Ljava/util/List;

    iput-object p4, p0, Lc/d/b/a/e/a/r71;->d:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/r71;->a:Lc/d/b/a/e/a/u71;

    iget-object v1, p0, Lc/d/b/a/e/a/r71;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/r71;->c:Ljava/util/List;

    iget-object v6, p0, Lc/d/b/a/e/a/r71;->d:Landroid/os/Bundle;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v10, Lc/d/b/a/e/a/dn;

    invoke-direct {v10}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v3, v0, Lc/d/b/a/e/a/u71;->f:Lc/d/b/a/e/a/f11;

    .line 2
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v4, v3, Lc/d/b/a/e/a/f11;->b:Lc/d/b/a/e/a/uk0;

    invoke-virtual {v4, v1}, Lc/d/b/a/e/a/uk0;->b(Ljava/lang/String;)Lc/d/b/a/e/a/ue;

    move-result-object v4

    iget-object v3, v3, Lc/d/b/a/e/a/f11;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, v1, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    const-string v4, "Couldn\'t create RTB adapter : "

    invoke-static {v4, v3}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 3
    :goto_0
    iget-object v3, v0, Lc/d/b/a/e/a/u71;->f:Lc/d/b/a/e/a/f11;

    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/f11;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ue;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v9, Lc/d/b/a/e/a/n11;

    invoke-direct {v9, v1, v3, v10}, Lc/d/b/a/e/a/n11;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/ue;Lc/d/b/a/e/a/dn;)V

    iget-object v1, v0, Lc/d/b/a/e/a/u71;->d:Landroid/content/Context;

    .line 4
    new-instance v4, Lc/d/b/a/c/b;

    invoke-direct {v4, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    iget-object v5, v0, Lc/d/b/a/e/a/u71;->g:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/os/Bundle;

    iget-object v0, v0, Lc/d/b/a/e/a/u71;->e:Lc/d/b/a/e/a/mg1;

    iget-object v8, v0, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    invoke-interface/range {v3 .. v9}, Lc/d/b/a/e/a/ue;->C2(Lc/d/b/a/c/a;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/xe;)V

    return-object v10
.end method
