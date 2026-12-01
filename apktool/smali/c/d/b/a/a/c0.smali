.class public final Lc/d/b/a/a/c0;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/b/c;

.field public static final b:[Lc/d/b/a/b/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lc/d/b/a/b/c;

    const-string v1, "additional_video_csi"

    const-wide/16 v2, 0x1

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/b/c;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lc/d/b/a/a/c0;->a:Lc/d/b/a/b/c;

    const/4 v1, 0x1

    new-array v1, v1, [Lc/d/b/a/b/c;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    sput-object v1, Lc/d/b/a/a/c0;->b:[Lc/d/b/a/b/c;

    return-void
.end method
