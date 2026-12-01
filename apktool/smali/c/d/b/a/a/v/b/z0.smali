.class public final synthetic Lc/d/b/a/a/v/b/z0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/net/Uri;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/v/b/z0;->a:Landroid/net/Uri;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/v/b/z0;->a:Landroid/net/Uri;

    sget-object v1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->m(Landroid/net/Uri;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
