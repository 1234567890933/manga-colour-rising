.class public final Lc/d/b/a/e/a/qu1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/su1;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/nu1;

.field public final synthetic b:Lc/d/b/a/e/a/du1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nu1;Lc/d/b/a/e/a/du1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/qu1;->a:Lc/d/b/a/e/a/nu1;

    iput-object p2, p0, Lc/d/b/a/e/a/qu1;->b:Lc/d/b/a/e/a/du1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/zt1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/zt1<",
            "*>;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/mu1;

    iget-object v1, p0, Lc/d/b/a/e/a/qu1;->a:Lc/d/b/a/e/a/nu1;

    iget-object v2, p0, Lc/d/b/a/e/a/qu1;->b:Lc/d/b/a/e/a/du1;

    .line 1
    iget-object v3, v1, Lc/d/b/a/e/a/du1;->c:Ljava/lang/Class;

    .line 2
    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/mu1;-><init>(Lc/d/b/a/e/a/nu1;Lc/d/b/a/e/a/du1;Ljava/lang/Class;)V

    return-object v0
.end method

.method public final b()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/qu1;->a:Lc/d/b/a/e/a/nu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/qu1;->b:Lc/d/b/a/e/a/du1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Class;)Lc/d/b/a/e/a/zt1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Q:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TQ;>;)",
            "Lc/d/b/a/e/a/zt1<",
            "TQ;>;"
        }
    .end annotation

    :try_start_0
    new-instance v0, Lc/d/b/a/e/a/mu1;

    iget-object v1, p0, Lc/d/b/a/e/a/qu1;->a:Lc/d/b/a/e/a/nu1;

    iget-object v2, p0, Lc/d/b/a/e/a/qu1;->b:Lc/d/b/a/e/a/du1;

    invoke-direct {v0, v1, v2, p1}, Lc/d/b/a/e/a/mu1;-><init>(Lc/d/b/a/e/a/nu1;Lc/d/b/a/e/a/du1;Ljava/lang/Class;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p1

    new-instance v0, Ljava/security/GeneralSecurityException;

    const-string v1, "Primitive type not supported"

    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final e()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/qu1;->a:Lc/d/b/a/e/a/nu1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/du1;->f()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method
