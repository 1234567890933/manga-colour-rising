.class public final synthetic Lc/d/b/a/e/a/gc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/fn;


# instance fields
.field public final a:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gc;->a:Lc/d/b/a/e/a/dn;

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/gc;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Lc/d/b/a/e/a/qb;

    const-string v2, "Cannot get Javascript Engine"

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/qb;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method
