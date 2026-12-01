.class public final synthetic Lc/d/b/a/e/a/up;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/kf2;


# static fields
.field public static final a:Lc/d/b/a/e/a/kf2;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/up;

    invoke-direct {v0}, Lc/d/b/a/e/a/up;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/up;->a:Lc/d/b/a/e/a/kf2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()[Lc/d/b/a/e/a/jf2;
    .locals 4

    const/4 v0, 0x3

    new-array v0, v0, [Lc/d/b/a/e/a/jf2;

    new-instance v1, Lc/d/b/a/e/a/og2;

    invoke-direct {v1}, Lc/d/b/a/e/a/og2;-><init>()V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Lc/d/b/a/e/a/wf2;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/wf2;-><init>(I)V

    const/4 v3, 0x1

    aput-object v1, v0, v3

    new-instance v1, Lc/d/b/a/e/a/lg2;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/lg2;-><init>(I)V

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method
