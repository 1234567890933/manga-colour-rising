.class public Lc/d/b/b/o/z;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final c:Lc/d/b/b/o/z;


# instance fields
.field public final a:Ljava/lang/Long;

.field public final b:Ljava/util/TimeZone;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/b/o/z;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Lc/d/b/b/o/z;-><init>(Ljava/lang/Long;Ljava/util/TimeZone;)V

    sput-object v0, Lc/d/b/b/o/z;->c:Lc/d/b/b/o/z;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Long;Ljava/util/TimeZone;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/b/o/z;->a:Ljava/lang/Long;

    iput-object p1, p0, Lc/d/b/b/o/z;->b:Ljava/util/TimeZone;

    return-void
.end method
