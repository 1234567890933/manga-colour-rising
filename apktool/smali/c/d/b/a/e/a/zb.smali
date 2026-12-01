.class public final Lc/d/b/a/e/a/zb;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static final b:Lc/d/b/a/a/v/b/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/a/v/b/t<",
            "Lc/d/b/a/e/a/ha;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lc/d/b/a/a/v/b/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/a/v/b/t<",
            "Lc/d/b/a/e/a/ha;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc/d/b/a/e/a/nb;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/xb;

    invoke-direct {v0}, Lc/d/b/a/e/a/xb;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/zb;->b:Lc/d/b/a/a/v/b/t;

    new-instance v0, Lc/d/b/a/e/a/yb;

    invoke-direct {v0}, Lc/d/b/a/e/a/yb;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/zb;->c:Lc/d/b/a/a/v/b/t;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v6, Lc/d/b/a/e/a/nb;

    sget-object v4, Lc/d/b/a/e/a/zb;->b:Lc/d/b/a/a/v/b/t;

    sget-object v5, Lc/d/b/a/e/a/zb;->c:Lc/d/b/a/a/v/b/t;

    move-object v0, v6

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/nb;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;Lc/d/b/a/a/v/b/t;Lc/d/b/a/a/v/b/t;)V

    iput-object v6, p0, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    return-void
.end method
