.class public final Lc/d/b/a/e/d/jb;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/z2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/d/z2<",
        "Lc/d/b/a/e/d/ib;",
        ">;"
    }
.end annotation


# static fields
.field public static c:Lc/d/b/a/e/d/jb;


# instance fields
.field public final b:Lc/d/b/a/e/d/z2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/z2<",
            "Lc/d/b/a/e/d/ib;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/d/jb;

    invoke-direct {v0}, Lc/d/b/a/e/d/jb;-><init>()V

    sput-object v0, Lc/d/b/a/e/d/jb;->c:Lc/d/b/a/e/d/jb;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/d/lb;

    invoke-direct {v0}, Lc/d/b/a/e/d/lb;-><init>()V

    .line 1
    new-instance v1, Lc/d/b/a/e/d/b3;

    invoke-direct {v1, v0}, Lc/d/b/a/e/d/b3;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->v(Lc/d/b/a/e/d/z2;)Lc/d/b/a/e/d/z2;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/jb;->b:Lc/d/b/a/e/d/z2;

    return-void
.end method

.method public static a()Z
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/jb;->c:Lc/d/b/a/e/d/jb;

    invoke-virtual {v0}, Lc/d/b/a/e/d/jb;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/ib;

    invoke-interface {v0}, Lc/d/b/a/e/d/ib;->zza()Z

    move-result v0

    return v0
.end method


# virtual methods
.method public final synthetic zza()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/jb;->b:Lc/d/b/a/e/d/z2;

    invoke-interface {v0}, Lc/d/b/a/e/d/z2;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/ib;

    return-object v0
.end method
