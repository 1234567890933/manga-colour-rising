.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "p"
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 29

    move-object/from16 v0, p0

    const-string v1, "000"

    iget-object v2, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 1
    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 2
    iget-object v3, v3, Le/a/a/c;->a:Ljava/lang/String;

    .line 3
    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    .line 4
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    .line 5
    invoke-static {v2}, Ltech/maryandrew/mangacolorizer/Utils;->h(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v7

    sput-object v7, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v7, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "shared preferences"

    const/4 v6, 0x0

    invoke-virtual {v2, v5, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v7

    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    new-instance v8, Lc/d/e/i;

    invoke-direct {v8}, Lc/d/e/i;-><init>()V

    sget-object v9, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    invoke-virtual {v8, v9}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "name2TimeMap"

    invoke-interface {v7, v9, v8}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 6
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    .line 7
    invoke-static {v2}, Ltech/maryandrew/mangacolorizer/Utils;->k(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v4

    sput-object v4, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v4, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2, v5, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    new-instance v3, Lc/d/e/i;

    invoke-direct {v3}, Lc/d/e/i;-><init>()V

    sget-object v4, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    invoke-virtual {v3, v4}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "time2NameMap"

    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 8
    iget-object v2, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 9
    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 10
    iget-object v3, v3, Le/a/a/c;->a:Ljava/lang/String;

    .line 11
    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-static {v2, v3, v4}, Ltech/maryandrew/mangacolorizer/Utils;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)V

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v3, 0x200

    const/16 v4, 0x500

    invoke-static {v3, v4, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    iget-object v4, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iput v6, v4, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    const/4 v15, 0x1

    :try_start_0
    invoke-virtual {v4}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v4

    const-string v7, "tflite_model_dir/new_josef.png"

    invoke-virtual {v4, v7}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v4

    invoke-static {v4}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v4

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v7

    invoke-virtual {v4, v7, v15}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v4

    iget-object v7, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v7, v7, Ltech/maryandrew/mangacolorizer/AddFileActivity;->K:[I

    const/16 v18, 0x0

    array-length v8, v7

    const/16 v20, 0x0

    const/16 v21, 0x0

    array-length v9, v7

    const/16 v23, 0x1

    move-object/from16 v16, v4

    move-object/from16 v17, v7

    move/from16 v19, v8

    move/from16 v22, v9

    invoke-virtual/range {v16 .. v23}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    const/high16 v7, 0x20000

    new-array v8, v7, [I

    const/16 v18, 0x0

    const/16 v19, 0x200

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x200

    const/16 v23, 0x100

    move-object/from16 v16, v4

    move-object/from16 v17, v8

    invoke-virtual/range {v16 .. v23}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/16 v12, 0x400

    const/16 v13, 0x200

    const/16 v14, 0x100

    move-object v7, v2

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/high16 v4, 0x40000

    new-array v4, v4, [I

    :try_start_1
    iget-object v7, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v7}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "pellets/"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v9, Ljava/text/DecimalFormat;

    invoke-direct {v9, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v10, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v10, v10, Ltech/maryandrew/mangacolorizer/AddFileActivity;->P:Le/a/a/r;

    .line 12
    iget v10, v10, Le/a/a/r;->d:I

    int-to-long v10, v10

    .line 13
    invoke-virtual {v9, v10, v11}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, ".png"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v7

    invoke-static {v7, v3, v3, v6}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v7

    iget-object v8, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-boolean v9, v8, Ltech/maryandrew/mangacolorizer/AddFileActivity;->H:Z

    if-eqz v9, :cond_0

    iget-object v7, v8, Ltech/maryandrew/mangacolorizer/AddFileActivity;->E:Landroid/graphics/Bitmap;

    invoke-static {v7, v3, v3, v6}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v7

    :cond_0
    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v13, 0x200

    const/16 v14, 0x200

    move-object v8, v4

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/16 v12, 0x200

    const/16 v13, 0x200

    const/16 v14, 0x200

    move-object v7, v2

    move-object v8, v4

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    new-instance v7, Ld/a/a/d;

    iget-object v8, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-static {v8}, Ltech/maryandrew/mangacolorizer/Utils;->n(Landroid/content/Context;)Ljava/nio/MappedByteBuffer;

    move-result-object v8

    invoke-virtual {v8}, Ljava/nio/MappedByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    move-result-object v8

    invoke-direct {v7, v8}, Ld/a/a/d;-><init>(Ljava/nio/ByteBuffer;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_0

    :catch_2
    const/4 v7, 0x0

    :goto_0
    move-object v14, v7

    invoke-virtual {v14, v6}, Ld/a/a/f;->c(I)Ld/a/a/h;

    move-result-object v7

    check-cast v7, Lorg/tensorflow/lite/TensorImpl;

    .line 14
    iget-object v7, v7, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 15
    new-instance v13, Ld/a/a/j/a/c;

    invoke-direct {v13, v7}, Ld/a/a/j/a/c;-><init>(Ld/a/a/a;)V

    invoke-virtual {v13, v2}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v14, v6}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v7

    check-cast v7, Lorg/tensorflow/lite/TensorImpl;

    .line 16
    iget-object v7, v7, Lorg/tensorflow/lite/TensorImpl;->c:[I

    .line 17
    invoke-virtual {v14, v6}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v8

    check-cast v8, Lorg/tensorflow/lite/TensorImpl;

    .line 18
    iget-object v8, v8, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 19
    invoke-static {v7, v8}, Ld/a/a/j/b/a;->d([ILd/a/a/a;)Ld/a/a/j/b/a;

    move-result-object v12

    sget-object v7, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/net/Uri;

    iget-object v8, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-boolean v9, v8, Ltech/maryandrew/mangacolorizer/AddFileActivity;->R:Z

    if-eqz v9, :cond_1

    return-void

    :cond_1
    const/16 v11, 0x64

    :try_start_3
    invoke-virtual {v8}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v7

    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v7, v8, v15}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v7

    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v7, v8, v15}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v10

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v8

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-le v8, v7, :cond_2

    mul-int/lit16 v8, v8, 0x200

    div-int/2addr v8, v7

    goto :goto_2

    :cond_2
    mul-int/lit16 v7, v7, 0x200

    div-int/2addr v7, v8

    :goto_2
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v3, v3, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v9

    iget-object v7, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 20
    invoke-virtual {v7, v10, v9}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->resize(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    const/16 v19, 0x0

    const/16 v20, 0x200

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x200

    const/16 v24, 0x200

    move-object/from16 v17, v9

    move-object/from16 v18, v4

    .line 21
    invoke-virtual/range {v17 .. v24}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_8

    const/16 v17, 0x0

    const/16 v18, 0x200

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x200

    const/16 v22, 0x200

    move-object v7, v2

    move-object v8, v4

    move-object/from16 v25, v9

    move/from16 v9, v17

    move-object v3, v10

    move/from16 v10, v18

    move/from16 v11, v19

    move-object v6, v12

    move/from16 v12, v20

    move-object/from16 v26, v13

    move/from16 v13, v21

    move-object/from16 v27, v14

    move/from16 v14, v22

    :try_start_4
    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    new-instance v7, Ljava/io/File;

    .line 22
    sget-object v8, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 23
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v10, Ljava/text/DecimalFormat;

    invoke-direct {v10, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v11, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v11, v11, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    add-int/2addr v11, v15

    int-to-long v11, v11

    invoke-virtual {v10, v11, v12}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, ".jpeg"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v7, v8, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_6

    move-object/from16 v8, v26

    :try_start_5
    invoke-virtual {v8, v2}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v8}, Ld/a/a/j/a/c;->a()Ljava/nio/ByteBuffer;

    move-result-object v9

    invoke-virtual {v9}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v9

    .line 24
    iget-object v10, v6, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    .line 25
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v10
    :try_end_5
    .catch Ljava/io/FileNotFoundException; {:try_start_5 .. :try_end_5} :catch_7

    move-object/from16 v11, v27

    :try_start_6
    invoke-virtual {v11, v9, v10}, Ld/a/a/f;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6}, Ld/a/a/j/b/a;->f()[I

    move-result-object v4

    const/16 v19, 0x0

    const/16 v20, 0x200

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x200

    const/16 v24, 0x200

    move-object/from16 v17, v25

    move-object/from16 v18, v4

    invoke-virtual/range {v17 .. v24}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    iget-object v9, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;
    :try_end_6
    .catch Ljava/io/FileNotFoundException; {:try_start_6 .. :try_end_6} :catch_5

    const/4 v10, 0x0

    .line 26
    :try_start_7
    invoke-virtual {v9, v5, v10}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v9

    const-string v12, "isConvertingToHighRes"

    invoke-interface {v9, v12, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v9

    sput-boolean v9, Ltech/maryandrew/mangacolorizer/Utils;->u:Z

    if-eqz v9, :cond_3

    .line 27
    iget-object v9, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    move-object/from16 v12, v25

    invoke-static {v9, v3, v12}, Ltech/maryandrew/mangacolorizer/Utils;->v(Lb/b/c/g;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v9

    goto :goto_3

    :cond_3
    move-object/from16 v12, v25

    move-object v9, v12

    :goto_3
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v12
    :try_end_7
    .catch Ljava/io/FileNotFoundException; {:try_start_7 .. :try_end_7} :catch_4

    const/16 v13, 0x200

    if-ne v12, v13, :cond_4

    :try_start_8
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v12

    if-ne v12, v13, :cond_4

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v12

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v14

    invoke-static {v3, v12, v14, v15}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v3

    iget-object v12, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 28
    invoke-virtual {v12, v9, v3}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->resize(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    move-object v9, v3

    .line 29
    :cond_4
    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-boolean v12, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->R:Z

    if-eqz v12, :cond_5

    return-void

    :cond_5
    iget v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    if-nez v3, :cond_6

    .line 30
    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 31
    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    .line 32
    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 33
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    :cond_6
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, v7}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    sget-object v12, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;
    :try_end_8
    .catch Ljava/io/FileNotFoundException; {:try_start_8 .. :try_end_8} :catch_3

    const/16 v14, 0x64

    :try_start_9
    invoke-virtual {v9, v12, v14, v3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v9, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->V:Ljava/util/ArrayList;

    iget v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v3, v7}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;
    :try_end_9
    .catch Ljava/io/FileNotFoundException; {:try_start_9 .. :try_end_9} :catch_9

    goto :goto_7

    :catch_3
    :goto_4
    const/16 v14, 0x64

    goto :goto_7

    :catch_4
    :goto_5
    const/16 v13, 0x200

    goto :goto_4

    :catch_5
    :goto_6
    const/4 v10, 0x0

    goto :goto_5

    :catch_6
    move-object/from16 v8, v26

    :catch_7
    move-object/from16 v11, v27

    goto :goto_6

    :catch_8
    move v10, v6

    move-object v6, v12

    move-object v8, v13

    move v13, v3

    move-object/from16 v28, v14

    move v14, v11

    move-object/from16 v11, v28

    :catch_9
    :goto_7
    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v7, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    add-int/2addr v7, v15

    iput v7, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    mul-int/2addr v7, v14

    iget v9, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->U:I

    div-int/2addr v7, v9

    iput v7, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->T:I

    new-instance v7, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;

    invoke-direct {v7, v0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity$p;)V

    invoke-virtual {v3, v7}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    move-object v12, v6

    move v6, v10

    move-object v14, v11

    move v3, v13

    move-object v13, v8

    goto/16 :goto_1

    :cond_7
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    new-instance v2, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;

    invoke-direct {v2, v0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity$p;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
