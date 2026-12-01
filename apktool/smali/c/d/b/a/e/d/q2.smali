.class public final Lc/d/b/a/e/d/q2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/d/q2;->a:Landroid/net/Uri;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;J)Lc/d/b/a/e/d/l2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/d/l2;->g:Ljava/lang/Object;

    .line 2
    new-instance v0, Lc/d/b/a/e/d/m2;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-direct {v0, p0, p1, p2}, Lc/d/b/a/e/d/m2;-><init>(Lc/d/b/a/e/d/q2;Ljava/lang/String;Ljava/lang/Long;)V

    return-object v0
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/d/l2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/d/l2;->g:Ljava/lang/Object;

    .line 2
    new-instance v0, Lc/d/b/a/e/d/r2;

    invoke-direct {v0, p0, p1, p2}, Lc/d/b/a/e/d/r2;-><init>(Lc/d/b/a/e/d/q2;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final c(Ljava/lang/String;Z)Lc/d/b/a/e/d/l2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Lc/d/b/a/e/d/l2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/d/l2;->g:Ljava/lang/Object;

    .line 2
    new-instance v0, Lc/d/b/a/e/d/p2;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-direct {v0, p0, p1, p2}, Lc/d/b/a/e/d/p2;-><init>(Lc/d/b/a/e/d/q2;Ljava/lang/String;Ljava/lang/Boolean;)V

    return-object v0
.end method
