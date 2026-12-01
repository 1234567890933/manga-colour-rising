.class public final Lc/d/b/a/e/d/fa;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/z2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/d/z2<",
        "Lc/d/b/a/e/d/ea;",
        ">;"
    }
.end annotation


# static fields
.field public static c:Lc/d/b/a/e/d/fa;


# instance fields
.field public final b:Lc/d/b/a/e/d/z2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/z2<",
            "Lc/d/b/a/e/d/ea;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/d/fa;

    invoke-direct {v0}, Lc/d/b/a/e/d/fa;-><init>()V

    sput-object v0, Lc/d/b/a/e/d/fa;->c:Lc/d/b/a/e/d/fa;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/d/ha;

    invoke-direct {v0}, Lc/d/b/a/e/d/ha;-><init>()V

    .line 1
    new-instance v1, Lc/d/b/a/e/d/b3;

    invoke-direct {v1, v0}, Lc/d/b/a/e/d/b3;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->v(Lc/d/b/a/e/d/z2;)Lc/d/b/a/e/d/z2;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/fa;->b:Lc/d/b/a/e/d/z2;

    return-void
.end method

.method public static a()Z
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/fa;->c:Lc/d/b/a/e/d/fa;

    invoke-virtual {v0}, Lc/d/b/a/e/d/fa;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/ea;

    invoke-interface {v0}, Lc/d/b/a/e/d/ea;->zza()Z

    move-result v0

    return v0
.end method


# virtual methods
.method public final synthetic zza()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/fa;->b:Lc/d/b/a/e/d/z2;

    invoke-interface {v0}, Lc/d/b/a/e/d/z2;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/ea;

    return-object v0
.end method
